/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.jwebmp.plugins.modernizr;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The input type DTO
 *
 * @author GedMarc
 * @version 1.0
 * @since Nov 21, 2016
 */
@SuppressWarnings("unchecked")
public class ModernizrInputTypesDto<J extends ModernizrInputTypesDto<J>>
{

	private Boolean search;
	private Boolean tel;
	private Boolean url;
	private Boolean email;
	private Boolean dateTime;
	private Boolean date;
	private Boolean month;
	private Boolean week;
	private Boolean time;
	@JsonProperty("datetime-local")
	private Boolean datetimeLocal;
	private Boolean number;
	private Boolean range;
	private Boolean collr;

	/**
	 * Constructor for the input types
	 */
	public ModernizrInputTypesDto()
	{
		//Nothing needed
	}

	/**
	 * Returns the search
	 *
	 * @return
	 */
	public Boolean getSearch()
	{
		return search;
	}

	/**
	 * Sets the search field
	 *
	 * @param search
	 */
	public J setSearch(Boolean search)
	{
		this.search = search;
		return (J) this;
	}

	/**
	 * Returns the tel number
	 *
	 * @return
	 */
	public Boolean getTel()
	{
		return tel;
	}

	/**
	 * Sets the tel number
	 *
	 * @param tel
	 */
	public J setTel(Boolean tel)
	{
		this.tel = tel;
		return (J) this;
	}

	/**
	 * Gets the URL
	 *
	 * @return
	 */
	public Boolean getUrl()
	{
		return url;
	}

	/**
	 * Sets the URL
	 *
	 * @param url
	 */
	public J setUrl(Boolean url)
	{
		this.url = url;
		return (J) this;
	}

	/**
	 * Gets the email portion
	 *
	 * @return
	 */
	public Boolean getEmail()
	{
		return email;
	}

	/**
	 * Sets the email portion
	 *
	 * @param email
	 */
	public J setEmail(Boolean email)
	{
		this.email = email;
		return (J) this;
	}

	/**
	 * Gets the date time availability
	 *
	 * @return
	 */
	public Boolean getDateTime()
	{
		return dateTime;
	}

	/**
	 * Sets the date time field
	 *
	 * @param dateTime
	 */
	public J setDateTime(Boolean dateTime)
	{
		this.dateTime = dateTime;
		return (J) this;
	}

	/**
	 * Gets the date
	 *
	 * @return
	 */
	public Boolean getDate()
	{
		return date;
	}

	/**
	 * Sets the date
	 *
	 * @param date
	 */
	public J setDate(Boolean date)
	{
		this.date = date;
		return (J) this;
	}

	/**
	 * Gets the month property
	 *
	 * @return
	 */
	public Boolean getMonth()
	{
		return month;
	}

	/**
	 * Sets the month property
	 *
	 * @param month
	 */
	public J setMonth(Boolean month)
	{
		this.month = month;
		return (J) this;
	}

	/**
	 * Gets the week property
	 *
	 * @return
	 */
	public Boolean getWeek()
	{
		return week;
	}

	/**
	 * Sets the week property
	 *
	 * @param week
	 */
	public J setWeek(Boolean week)
	{
		this.week = week;
		return (J) this;
	}

	/**
	 * Gets if the time property is supported
	 *
	 * @return
	 */
	public Boolean getTime()
	{
		return time;
	}

	/**
	 * Sets if the time property is supported
	 *
	 * @param time
	 */
	public J setTime(Boolean time)
	{
		this.time = time;
		return (J) this;
	}

	/**
	 * Gets if the date time local property is supported
	 *
	 * @return
	 */
	public Boolean getDatetimeLocal()
	{
		return datetimeLocal;
	}

	/**
	 * Sets if the date time local property is supported
	 *
	 * @param datetimeLocal
	 */
	public J setDatetimeLocal(Boolean datetimeLocal)
	{
		this.datetimeLocal = datetimeLocal;
		return (J) this;
	}

	/**
	 * Gets if numbers are supported
	 *
	 * @return
	 */
	public Boolean getNumber()
	{
		return number;
	}

	/**
	 * Sets if numbers are supported
	 *
	 * @param number
	 */
	public J setNumber(Boolean number)
	{
		this.number = number;
		return (J) this;
	}

	/**
	 * Gets if the range is available
	 *
	 * @return
	 */
	public Boolean getRange()
	{
		return range;
	}

	/**
	 * Sets the range availabity property
	 *
	 * @param range
	 */
	public J setRange(Boolean range)
	{
		this.range = range;
		return (J) this;
	}

	/**
	 * If collr is supported
	 *
	 * @return
	 */
	public Boolean getCollr()
	{
		return collr;
	}

	/**
	 * If collr is supported
	 *
	 * @param collr
	 */
	public J setCollr(Boolean collr)
	{
		this.collr = collr;
		return (J) this;
	}

}
